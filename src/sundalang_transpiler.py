#!/usr/bin/env python3
"""
SundaLang Transpiler - Mengkonversi kode SundaLang ke Java
Versi: 0.1.0 (Proof of Concept)

Penggunaan:
    python sundalang_transpiler.py input.sunda [output.java]
"""

import re
import sys
import os
from typing import Dict, List, Tuple

class SundaLangTranspiler:
    def __init__(self):
        # Mapping kata kunci SundaLang ke Java (Versi yang diperbaiki)
        self.keyword_mapping = {
            # Package dan Import
            'paket': 'package',
            'lebetkeun': 'import',
            'asupkeun': 'import',  # backward compatibility
            
            # Class dan Interface
            'kelas': 'class',
            'antarmuka': 'interface',
            
            # Access Modifiers
            'umum': 'public',
            'pribadi': 'private',
            'dijaga': 'protected',
            'dilindungi': 'protected',  # backward compatibility
            'statis': 'static',
            'tetep': 'final',
            'konstanta': 'final',  # backward compatibility
            'teu_lengkep': 'abstract',
            'abstrak': 'abstract',  # backward compatibility
            'sinkron': 'synchronized',
            
            # Object Creation
            'anyar': 'new',
            
            # Control Flow - multiple alternatives
            'mun': 'if',
            'upami': 'if',
            'lamun': 'if',
            'sanes': 'else',
            'tapi': 'else',
            'pilih': 'switch',
            'sakumaha': 'switch',  # backward compatibility
            'kasus': 'case',
            'standar': 'default',
            'pikeun': 'for',
            'bari': 'while',
            'samentawis': 'while',  # backward compatibility
            'pigawe': 'do',
            'laksanakeun': 'do',  # backward compatibility
            'balikkeun': 'return',
            'balik': 'return',  # short form
            'mikeun': 'return',  # backward compatibility
            'stop': 'break',
            'eureun': 'break',  # backward compatibility
            'tuluykeun': 'continue',
            'teruskeun': 'continue',  # backward compatibility
            
            # Exception Handling
            'coba': 'try',
            'cokot': 'catch',
            'tangkep': 'catch',  # backward compatibility
            'ahirna': 'finally',
            'tungtungna': 'finally',
            'buang': 'throw',
            'lempar': 'throw',  # backward compatibility
            
            # Inheritance
            'turun_ti': 'extends',
            'turunan': 'extends',  # backward compatibility
            'ngalaksanakeun': 'implements',
            'ngalarapkeun': 'implements',  # backward compatibility
            
            # Special Keywords
            'ieu': 'this',
            'indung': 'super',
            
            # Boolean Literals
            'leres': 'true',
            'bener': 'true',  # backward compatibility
            'lepat': 'false',
            'palsu': 'false',  # backward compatibility
            'kosong': 'null',
            
            # Method names
            'utama': 'main',
        }
        
        # Mapping tipe data (Versi yang diperbaiki)
        self.type_mapping = {
            # Tipe data numerik
            'wilangan': 'int',
            'bilangan': 'int',  # backward compatibility
            'wilangan_panjang': 'long',
            'bilangan_panjang': 'long',  # backward compatibility
            'gedé': 'long',  # untuk bilangan besar
            'desimal': 'float',
            'pecah': 'float',  # backward compatibility
            'ganda': 'double',  # untuk desimal presisi ganda
            'desimal_gede': 'double',
            'pecah_gede': 'double',  # backward compatibility
            
            # Tipe data lainnya
            'huruf': 'char',
            'teks': 'String',
            'leres_lepat': 'boolean',
            'bener_salah': 'boolean',  # backward compatibility
            'henteu_aya': 'void',
            
            # Collections
            'daptar': 'List',
            'List': 'List',
            'ArrayList': 'ArrayList',
            'peta': 'Map',
            'set': 'Set',
            
            # Concurrency
            'benang': 'Thread',
        }
        
        # Pattern untuk mendeteksi berbagai konstruksi bahasa
        self.patterns = {
            'package': r'\bpaket\s+([\w\.]+)\s*;',
            'import': r'\basupkeun\s+([\w\.\*]+)\s*;',
            'class': r'\b(umum\s+)?kelas\s+(\w+)',
            'interface': r'\b(umum\s+)?antarmuka\s+(\w+)',
            'method': r'\b((?:umum|pribadi|dilindungi|statis|konstanta)\s+)*([\w<>\[\]]+)\s+(\w+)\s*\(',
            'field': r'\b((?:umum|pribadi|dilindungi|statis|konstanta)\s+)*([\w<>\[\]]+)\s+(\w+)\s*[;=]',
            'generic_type': r'\b(daptar|peta)\s*<([^>]+)>',
            'array_type': r'\b(\w+)\s*\[\s*\]',
        }
    
    def transpile_file(self, input_file: str, output_file: str = None) -> str:
        """Transpile file SundaLang ke Java"""
        try:
            with open(input_file, 'r', encoding='utf-8') as f:
                sunda_code = f.read()
            
            java_code = self.transpile_code(sunda_code)
            
            if output_file:
                with open(output_file, 'w', encoding='utf-8') as f:
                    f.write(java_code)
                print(f"Transpilasi berhasil: {input_file} -> {output_file}")
            
            return java_code
            
        except FileNotFoundError:
            print(f"Error: File {input_file} tidak ditemukan")
            return ""
        except Exception as e:
            print(f"Error saat transpilasi: {e}")
            return ""
    
    def transpile_code(self, sunda_code: str) -> str:
        """Transpile kode SundaLang ke Java"""
        java_code = sunda_code
        
        # 1. Transpile tipe data primitif dulu
        java_code = self._transpile_primitive_types(java_code)
        
        # 2. Transpile tipe generik (daptar<T>, peta<K,V>) setelah primitive types
        java_code = self._transpile_generic_types(java_code)
        
        # 3. Transpile tipe array
        java_code = self._transpile_array_types(java_code)
        
        # 4. Transpile kata kunci
        java_code = self._transpile_keywords(java_code)
        
        # 5. Perbaiki import statements
        java_code = self._fix_imports(java_code)
        
        return java_code
    
    def _transpile_generic_types(self, code: str) -> str:
        """Transpile tipe generik seperti daptar<T> ke List<T>"""
        # Transpile daptar<T> ke List<T>
        code = re.sub(r'daptar<([^>]+)>', r'List<\1>', code)
        
        # Transpile peta<K,V> ke Map<K,V>
        code = re.sub(r'peta<([^,]+),\s*([^>]+)>', r'Map<\1, \2>', code)
        
        # Fix primitive types in generics (convert to wrapper classes)
        primitive_to_wrapper = {
            'int': 'Integer',
            'float': 'Float', 
            'double': 'Double',
            'long': 'Long',
            'boolean': 'Boolean',
            'char': 'Character',
            'byte': 'Byte',
            'short': 'Short'
        }
        
        for primitive, wrapper in primitive_to_wrapper.items():
            # Replace primitive types in generic declarations
            code = re.sub(rf'<{primitive}>', f'<{wrapper}>', code)
            code = re.sub(rf'<([^,<>]+),\s*{primitive}>', rf'<\1, {wrapper}>', code)
            code = re.sub(rf'<{primitive},\s*([^,<>]+)>', rf'<{wrapper}, \1>', code)
        
        return code
    
    def _transpile_array_types(self, code: str) -> str:
        """Transpile tipe array"""
        # Ganti tipe[] dengan tipe yang sudah ditranslasi
        for sunda_type, java_type in self.type_mapping.items():
            pattern = f'\\b{sunda_type}\\s*\\[\\s*\\]'
            replacement = f'{java_type}[]'
            code = re.sub(pattern, replacement, code)
        
        return code
    
    def _transpile_primitive_types(self, code: str) -> str:
        """Transpile tipe data primitif"""
        for sunda_type, java_type in self.type_mapping.items():
            # Gunakan word boundary untuk menghindari partial match
            pattern = f'\\b{sunda_type}\\b'
            code = re.sub(pattern, java_type, code)
        
        return code
    
    def _transpile_keywords(self, code: str) -> str:
        """Transpile kata kunci SundaLang ke Java"""
        # Replace logical operators first (before keywords)
        logical_operators = {
            'jeung': '&&',
            'atawa': '||',
            'henteu': '!'
        }
        
        for sunda_op, java_op in logical_operators.items():
            pattern = f'\\b{sunda_op}\\b'
            code = re.sub(pattern, java_op, code)
        
        for sunda_keyword, java_keyword in self.keyword_mapping.items():
            # Gunakan word boundary untuk menghindari partial match
            pattern = f'\\b{sunda_keyword}\\b'
            code = re.sub(pattern, java_keyword, code)
        
        return code
    
    def _fix_imports(self, code: str) -> str:
        """Perbaiki import statements untuk tipe yang ditranslasi"""
        lines = code.split('\n')
        fixed_lines = []
        imports_to_add = []
        package_line_index = -1
        
        # Cek apakah perlu menambahkan import
        code_content = '\n'.join(lines)
        if 'List<' in code_content and not 'import java.util.List' in code_content:
            imports_to_add.append('import java.util.List;')
        if 'ArrayList<' in code_content and not 'import java.util.ArrayList' in code_content:
            imports_to_add.append('import java.util.ArrayList;')
        if 'Map<' in code_content and not 'import java.util.Map' in code_content:
            imports_to_add.append('import java.util.Map;')
        
        # Temukan posisi setelah package declaration
        for i, line in enumerate(lines):
            if line.strip().startswith('package '):
                package_line_index = i
                break
        
        # Tambahkan baris-baris dengan import yang benar
        for i, line in enumerate(lines):
            fixed_lines.append(line)
            # Setelah package declaration, tambahkan import yang diperlukan
            if i == package_line_index and imports_to_add:
                fixed_lines.append('')  # Baris kosong
                fixed_lines.extend(imports_to_add)
        
        return '\n'.join(fixed_lines)
    
    def validate_syntax(self, code: str) -> List[str]:
        """Validasi sintaks dasar (sederhana)"""
        errors = []
        lines = code.split('\n')
        
        for i, line in enumerate(lines, 1):
            line = line.strip()
            if not line or line.startswith('//'):
                continue
            
            # Cek kurung kurawal yang tidak seimbang
            open_braces = line.count('{')
            close_braces = line.count('}')
            
            # Cek titik koma yang hilang pada statement
            if (line.endswith('}') == False and 
                not line.endswith('{') and 
                not line.endswith(';') and 
                not any(keyword in line for keyword in ['mun', 'sanes', 'pikeun', 'samentawis', 'coba', 'tangkep', 'ahirna']) and
                not line.startswith('paket') and
                not line.startswith('asupkeun') and
                '(' in line and ')' in line):
                errors.append(f"Baris {i}: Kemungkinan titik koma hilang")
        
        return errors

def main():
    if len(sys.argv) < 2:
        print("Penggunaan: python sundalang_transpiler.py input.sunda [output.java]")
        print("Contoh: python sundalang_transpiler.py Hello.sunda Hello.java")
        return
    
    input_file = sys.argv[1]
    output_file = sys.argv[2] if len(sys.argv) > 2 else None
    
    # Jika output file tidak diberikan, buat dari input file
    if not output_file:
        base_name = os.path.splitext(input_file)[0]
        output_file = base_name + '.java'
    
    transpiler = SundaLangTranspiler()
    
    # Validasi file input
    if not os.path.exists(input_file):
        print(f"Error: File {input_file} tidak ditemukan")
        return
    
    # Transpile
    java_code = transpiler.transpile_file(input_file, output_file)
    
    if java_code:
        # Validasi sintaks sederhana
        errors = transpiler.validate_syntax(java_code)
        if errors:
            print("\nPeringatan sintaks:")
            for error in errors:
                print(f"  {error}")
        
        print(f"\nHasil transpilasi disimpan di: {output_file}")
        print("\nUntuk mengkompilasi ke bytecode Java:")
        print(f"  javac {output_file}")
        
        # Tampilkan preview hasil
        print("\n=== Preview Hasil Transpilasi ===")
        lines = java_code.split('\n')
        for i, line in enumerate(lines[:20], 1):  # Tampilkan 20 baris pertama
            print(f"{i:2d}: {line}")
        
        if len(lines) > 20:
            print(f"... dan {len(lines) - 20} baris lainnya")

if __name__ == '__main__':
    main()