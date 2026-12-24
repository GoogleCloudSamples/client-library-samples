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

# [START documentai_v1beta3_documentservice_documents_batchdelete]
import sys
import time

import google.api_core.exceptions
from google.cloud import documentai_v1beta3


def batch_delete_documents(
    project_id: str, location_id: str, processor_id: str
) -> None:
    """Deletes a batch of documents from a Document AI dataset.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the service is located (for example, 'us').
        processor_id: The server-generated ID of the processor (for example, 'example-processor-id').
    """
    # Initialize the client configured for the specified regional endpoint
    client = documentai_v1beta3.DocumentServiceClient(
        client_options={"api_endpoint": f"{location_id}-documentai.googleapis.com"}
    )

    dataset = (
        f"projects/{project_id}/locations/{location_id}/processors/{processor_id}/dataset"
    )
    dataset_documents = documentai_v1beta3.BatchDatasetDocuments(
        filter='DisplayName="example.pdf"'
    )

    request = documentai_v1beta3.BatchDeleteDocumentsRequest(
        dataset=dataset,
        dataset_documents=dataset_documents,
    )

    try:
        operation = client.batch_delete_documents(request=request)
        # Poll the long-running operation directly to avoid a proto response type
        # mismatch between BatchDeleteDocumentsResponse and google.protobuf.Empty.
        lro = operation.operation
        deadline = time.monotonic() + 300
        while not lro.done:
            if time.monotonic() > deadline:
                raise TimeoutError(
                    f"Operation {lro.name} did not complete within 300s."
                )
            time.sleep(1)
            lro = client.get_operation(request={"name": lro.name})
        if lro.HasField("error"):
            raise google.api_core.exceptions.from_grpc_status(
                status_code=lro.error.code,
                message=lro.error.message,
                errors=(lro.error,),
                response=lro,
            )
        print("Batch delete operation completed successfully.")
    except google.api_core.exceptions.GoogleAPICallError as err:
        sys.stderr.write(
            f"error: batch_delete_documents failed for project_id={project_id}, "
            f"location_id={location_id}, processor_id={processor_id}: {err}\n"
        )
        raise
# [END documentai_v1beta3_documentservice_documents_batchdelete]