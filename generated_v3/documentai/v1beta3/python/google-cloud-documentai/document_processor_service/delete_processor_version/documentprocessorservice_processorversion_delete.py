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

# [START documentai_v1beta3_documentprocessorservice_processorversion_delete]
import sys

from google.api_core.client_options import ClientOptions
import google.api_core.exceptions
from google.cloud import documentai_v1beta3


def delete_processor_version(
    project_id: str,
    location_id: str,
    processor_id: str,
    processor_version_id: str,
) -> None:
    """Deletes a Document AI processor version.

    Args:
        project_id: The Google Cloud project ID hosting the processor.
        location_id: The Document AI processor location (for example, 'us' or 'eu').
        processor_id: The server-generated ID of the processor.
        processor_version_id: The ID of the processor version to delete.
    """
    client_options = ClientOptions(
        api_endpoint=f"{location_id}-documentai.googleapis.com"
    )
    client = documentai_v1beta3.DocumentProcessorServiceClient(
        client_options=client_options
    )

    name = client.processor_version_path(
        project_id, location_id, processor_id, processor_version_id
    )

    request = documentai_v1beta3.DeleteProcessorVersionRequest(name=name)

    try:
        # DeleteProcessorVersion is a long-running operation.
        operation = client.delete_processor_version(request=request)
        print(f"Waiting for operation to complete: {operation.operation.name}")

        operation.result()
        print(f"Deleted processor version: {name}")
        print(f"Resource ID: {processor_version_id}")
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"error: failed to delete processor version {processor_version_id} "
            f"in project {project_id}, location {location_id}, "
            f"processor {processor_id}: {exc}",
            file=sys.stderr,
        )
        raise
# [END documentai_v1beta3_documentprocessorservice_processorversion_delete]