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

# [START documentai_v1beta3_documentprocessorservice_batch_process_documents]
import sys

import google.api_core.exceptions
from google.cloud import documentai_v1beta3


def batch_process_documents(
    project_id: str, location_id: str, processor_id: str, bucket_name: str
) -> None:
    """Batch processes documents in Cloud Storage using a Document AI processor.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud location where the processor is hosted (for example, 'us' or 'eu').
        processor_id: The server-generated ID of the processor.
        bucket_name: The Cloud Storage bucket containing input documents and receiving output.
    """
    # Configure the client endpoint for the specified processor location
    client_options = {"api_endpoint": f"{location_id}-documentai.googleapis.com"}
    regional_client = documentai_v1beta3.DocumentProcessorServiceClient(
        client_options=client_options
    )

    name = f"projects/{project_id}/locations/{location_id}/processors/{processor_id}"
    input_documents = documentai_v1beta3.BatchDocumentsInputConfig(
        gcs_prefix=documentai_v1beta3.GcsPrefix(
            gcs_uri_prefix=f"gs://{bucket_name}/input/"
        )
    )
    document_output_config = documentai_v1beta3.DocumentOutputConfig(
        gcs_output_config=documentai_v1beta3.DocumentOutputConfig.GcsOutputConfig(
            gcs_uri=f"gs://{bucket_name}/output/"
        )
    )

    request = documentai_v1beta3.BatchProcessRequest(
        name=name,
        input_documents=input_documents,
        document_output_config=document_output_config,
    )

    try:
        operation = regional_client.batch_process_documents(request=request)
        print(f"Waiting for operation to complete: {operation.operation.name}")
        operation.result()
        print(f"Operation ID: {operation.operation.name}")
        print(f"Output GCS URI: gs://{bucket_name}/output/")
        print(f"Processor Name: {name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: batch_process_documents failed for project_id={project_id}, "
            f"location_id={location_id}, processor_id={processor_id}, "
            f"bucket_name={bucket_name}: {e}",
            file=sys.stderr,
        )
        raise
# [END documentai_v1beta3_documentprocessorservice_batch_process_documents]