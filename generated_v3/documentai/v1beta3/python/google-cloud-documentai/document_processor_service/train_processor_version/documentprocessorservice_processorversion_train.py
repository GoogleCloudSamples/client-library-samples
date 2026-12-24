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

# [START documentai_v1beta3_documentprocessorservice_train_processor_version]
import sys

import google.api_core.exceptions
from google.cloud import documentai_v1beta3


def train_processor_version(
    project_id: str, location_id: str, processor_id: str
) -> None:
    """Trains a new processor version for an existing Document AI processor.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location hosting the processor (for example,
          'us', 'eu').
        processor_id: The server-generated ID of the processor.
    """
    # Connect to the regional endpoint hosting the processor.
    regional_client = documentai_v1beta3.DocumentProcessorServiceClient(
        client_options={
            "api_endpoint": f"{location_id}-documentai.googleapis.com"
        }
    )

    parent = f"projects/{project_id}/locations/{location_id}/processors/{processor_id}"
    processor_version = documentai_v1beta3.ProcessorVersion(
        display_name="example-processor-version",
    )

    base_processor_version = None
    for version in regional_client.list_processor_versions(parent=parent):
        if "pretrained-foundation-model" in version.name:
            base_processor_version = version.name
            break

    request = documentai_v1beta3.TrainProcessorVersionRequest(
        parent=parent,
        processor_version=processor_version,
        base_processor_version=base_processor_version,
    )

    try:
        operation = regional_client.train_processor_version(request=request)
        print(f"Waiting for operation to finish: {operation.operation.name}")
        response = operation.result()
        print(f"Trained processor version: {response.processor_version}")
    except google.api_core.exceptions.GoogleAPICallError as err:
        print(
            f"error: failed to train processor version "
            f"(project_id={project_id}, location_id={location_id}, processor_id={processor_id}): {err}",
            file=sys.stderr,
        )
        raise
# [END documentai_v1beta3_documentprocessorservice_train_processor_version]