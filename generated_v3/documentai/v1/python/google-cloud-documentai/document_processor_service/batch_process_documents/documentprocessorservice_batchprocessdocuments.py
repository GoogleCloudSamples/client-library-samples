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

# [START documentai_v1_documentprocessorservice_batch_process_documents]
import sys

import google.api_core.exceptions
from google.cloud import documentai_v1

client = documentai_v1.DocumentProcessorServiceClient()


def batch_process_documents(
    project_id: str,
    location_id: str,
    processor_id: str,
    gcs_input_uri: str,
    gcs_output_uri: str,
) -> None:
    """Use the batch_process_documents method to process documents in batches.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or multi-region where the processor
          is located (for example, 'us' or 'eu').
        processor_id: The server-generated ID of the processor, retrieved from
          an existing processor or list processors call.
        gcs_input_uri: The Cloud Storage URI of the input document to process.
        gcs_output_uri: The Cloud Storage URI prefix where batch processing
          results are stored.
    """
    name = f"projects/{project_id}/locations/{location_id}/processors/{processor_id}"

    gcs_document = documentai_v1.GcsDocument(
        gcs_uri=gcs_input_uri,
        mime_type="application/pdf",
    )
    gcs_documents = documentai_v1.GcsDocuments(documents=[gcs_document])
    input_documents = documentai_v1.BatchDocumentsInputConfig(
        gcs_documents=gcs_documents
    )

    gcs_output_config = documentai_v1.DocumentOutputConfig.GcsOutputConfig(
        gcs_uri=gcs_output_uri
    )
    document_output_config = documentai_v1.DocumentOutputConfig(
        gcs_output_config=gcs_output_config
    )

    request = documentai_v1.BatchProcessRequest(
        name=name,
        input_documents=input_documents,
        document_output_config=document_output_config,
    )

    try:
        operation = client.batch_process_documents(request=request)
        operation.result()
        print(f"Batch processing completed: {operation.operation.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            "Error: Check that the processor and Cloud Storage paths exist and the IDs are correct: "
            f"{e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: BatchProcessDocuments failed for processor {processor_id} "
            f"in location {location_id} and project {project_id}: {e}",
            file=sys.stderr,
        )
# [END documentai_v1_documentprocessorservice_batch_process_documents]