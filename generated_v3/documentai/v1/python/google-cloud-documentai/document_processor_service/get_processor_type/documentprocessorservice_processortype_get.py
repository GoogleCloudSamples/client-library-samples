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

# [START documentai_v1_documentprocessorservice_processortype_get]
import sys

import google.api_core.exceptions
from google.cloud import documentai_v1


def get_processor_type(
    project_id: str, location_id: str, processor_type_id: str
) -> None:
    """Gets a processor type from Document AI.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The location ID where Document AI is enabled.
        processor_type_id: The processor type identifier.
    """
    client = documentai_v1.DocumentProcessorServiceClient(
        client_options={
            "api_endpoint": f"{location_id}-documentai.googleapis.com"
        }
    )

    name = client.processor_type_path(
        project_id, location_id, processor_type_id
    )

    request = documentai_v1.GetProcessorTypeRequest(name=name)

    try:
        response = client.get_processor_type(request=request)
        print(f"Processor type name: {response.name}")
        print(f"Type: {response.type_}")
        print(f"Category: {response.category}")
        print(f"Allow creation: {response.allow_creation}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to get processor type {processor_type_id} in "
            f"project {project_id} location {location_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END documentai_v1_documentprocessorservice_processortype_get]