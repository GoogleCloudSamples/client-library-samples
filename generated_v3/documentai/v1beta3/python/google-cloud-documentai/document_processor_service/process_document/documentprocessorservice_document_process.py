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

# [START documentai_v1beta3_documentprocessorservice_process_document]
import sys

import google.api_core.exceptions
from google.cloud import documentai_v1beta3


def process_document(project_id: str, location_id: str, processor_id: str) -> None:
    """Use the process_document method

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location where the processor is deployed, such as 'us' or 'eu'.
        processor_id: The server-generated ID of the processor, obtained from an existing processor resource.
    """
    client = documentai_v1beta3.DocumentProcessorServiceClient(
        client_options={"api_endpoint": f"{location_id}-documentai.googleapis.com"}
    )

    name = f"projects/{project_id}/locations/{location_id}/processors/{processor_id}"

    # Build a valid minimal 1-page PDF document inline with accurate xref offsets.
    header = b"%PDF-1.4\n"
    obj1 = b"1 0 obj\n<< /Type /Catalog /Pages 2 0 R >>\nendobj\n"
    obj2 = b"2 0 obj\n<< /Type /Pages /Kids [3 0 R] /Count 1 >>\nendobj\n"
    obj3 = (
        b"3 0 obj\n"
        b"<< /Type /Page /Parent 2 0 R /MediaBox [0 0 612 792] /Resources <<>> >>\n"
        b"endobj\n"
    )
    xref_offset = len(header) + len(obj1) + len(obj2) + len(obj3)
    xref_and_trailer = (
        f"xref\n0 4\n"
        f"0000000000 65535 f \n"
        f"{len(header):010d} 00000 n \n"
        f"{len(header) + len(obj1):010d} 00000 n \n"
        f"{len(header) + len(obj1) + len(obj2):010d} 00000 n \n"
        f"trailer\n<< /Size 4 /Root 1 0 R >>\n"
        f"startxref\n{xref_offset}\n%%EOF\n"
    ).encode("latin-1")
    pdf_content = header + obj1 + obj2 + obj3 + xref_and_trailer

    raw_document = documentai_v1beta3.RawDocument(
        content=pdf_content,
        mime_type="application/pdf",
    )

    request = documentai_v1beta3.ProcessRequest(
        name=name,
        raw_document=raw_document,
    )

    try:
        response = client.process_document(request=request)
        print(f"Document processed successfully. Detected text: {response.document.text}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the processor exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: ProcessDocument request failed for processor {processor_id} in location {location_id} and project {project_id}: {e}",
            file=sys.stderr,
        )
# [END documentai_v1beta3_documentprocessorservice_process_document]