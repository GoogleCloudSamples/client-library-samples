# Copyright 2026 Google LLC
#
# Licensed under the Apache License, Version 2.0 (the "License");
# you may not use this file except in compliance with the License.
# You may obtain a copy of the License at
#
#     http://www.apache.org/licenses/LICENSE-2.0
#
# Unless required by applicable law or agreed to in writing, software
# distributed under the License is distributed on an "AS IS" BASIS,
# WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
# See the License for the specific language governing permissions and
# limitations under the License.

# [START vision_v1p4beta1_imageannotator_batch_annotate_files]
import sys

import google.api_core.exceptions
from google.cloud import vision_v1p4beta1


def batch_annotate_files() -> None:
    """Perform document text detection on a batch of files."""
    client = vision_v1p4beta1.ImageAnnotatorClient()

    # Minimal valid 1-page PDF file content
    pdf_content = (
        b"%PDF-1.4\n"
        b"1 0 obj\n<< /Type /Catalog /Pages 2 0 R >>\nendobj\n"
        b"2 0 obj\n<< /Type /Pages /Kids [3 0 R] /Count 1 >>\nendobj\n"
        b"3 0 obj\n<< /Type /Page /Parent 2 0 R /Resources <<>> /MediaBox [0 0 612 792] >>\nendobj\n"
        b"xref\n"
        b"0 4\n"
        b"0000000000 65535 f \r\n"
        b"0000000009 00000 n \r\n"
        b"0000000052 00000 n \r\n"
        b"0000000109 00000 n \r\n"
        b"trailer\n<< /Size 4 /Root 1 0 R >>\n"
        b"startxref\n196\n%%EOF\n"
    )

    requests = [
        vision_v1p4beta1.AnnotateFileRequest(
            input_config=vision_v1p4beta1.InputConfig(
                mime_type="application/pdf",
                content=pdf_content,
            ),
            features=[
                vision_v1p4beta1.Feature(
                    type_=vision_v1p4beta1.Feature.Type.DOCUMENT_TEXT_DETECTION
                )
            ],
            pages=[1],
        )
    ]

    try:
        response = client.batch_annotate_files(requests=requests)
        for file_response in response.responses:
            print(f"Processed file with {file_response.total_pages} page(s).")
            for page_response in file_response.responses:
                print(
                    f"Full text annotation length: {len(page_response.full_text_annotation.text)}"
                )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(f"Error: BatchAnnotateFiles request failed: {e}", file=sys.stderr)


# [END vision_v1p4beta1_imageannotator_batch_annotate_files]