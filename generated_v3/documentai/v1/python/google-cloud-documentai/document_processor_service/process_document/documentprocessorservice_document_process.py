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

# [START documentai_v1_documentprocessorservice_process_document]
import sys

import google.api_core.exceptions
from google.cloud import documentai_v1


def process_document(project_id: str, location_id: str, processor_id: str) -> None:
    """Processes a document using the Document AI DocumentProcessorService.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the processor is hosted (for example, 'us' or 'eu').
        processor_id: The server-generated ID of the processor (for example, 'example-processor-id').
    """
    client = documentai_v1.DocumentProcessorServiceClient(
        client_options={"api_endpoint": f"{location_id}-documentai.googleapis.com"}
    )

    name = f"projects/{project_id}/locations/{location_id}/processors/{processor_id}"

    # Inline sample PDF document byte stream.
    pdf_content = (
        b"%PDF-1.4\n"
        b"1 0 obj\n<</Type /Catalog /Pages 2 0 R>>\nendobj\n"
        b"2 0 obj\n<</Type /Pages /Kids [3 0 R] /Count 1>>\nendobj\n"
        b"3 0 obj\n<</Type /Page /Parent 2 0 R /Resources <<>> /MediaBox [0 0 612 792]>>\nendobj\n"
        b"xref\n0 4\n"
        b"0000000000 65535 f \n"
        b"0000000009 00000 n \n"
        b"0000000058 00000 n \n"
        b"0000000115 00000 n \n"
        b"trailer\n<</Size 4 /Root 1 0 R>>\n"
        b"startxref\n"
        b"193\n"
        b"%%EOF\n"
    )

    raw_document = documentai_v1.RawDocument(
        content=pdf_content,
        mime_type="application/pdf",
    )

    request = documentai_v1.ProcessRequest(
        name=name,
        raw_document=raw_document,
    )

    try:
        response = client.process_document(request=request)
        print(f"Document processed successfully. Text: {response.document.text}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: ProcessDocument request failed for processor {processor_id} in location {location_id} and project {project_id}: {e}",
            file=sys.stderr,
        )
# [END documentai_v1_documentprocessorservice_process_document]