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

# [START documentai_v1_documentprocessorservice_processors_list]
import sys

from google.api_core.client_options import ClientOptions
import google.api_core.exceptions
from google.cloud import documentai_v1


def list_processors(project_id: str, location_id: str) -> None:
    """Lists Document AI processors in the specified project and location.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Document AI multi-region (for example, 'us' or 'eu').
    """
    client = documentai_v1.DocumentProcessorServiceClient(
        client_options=ClientOptions(
            api_endpoint=f"{location_id}-documentai.googleapis.com"
        )
    )
    parent = f"projects/{project_id}/locations/{location_id}"

    request = documentai_v1.ListProcessorsRequest(
        parent=parent,
    )

    try:
        response = client.list_processors(request=request)
        for processor in response:
            print(f"Processor name: {processor.name}")
            print(f"Display name: {processor.display_name}")
            print(f"Type: {processor.type_}")
            print(f"State: {processor.state.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: list_processors failed for project_id={project_id} location_id={location_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END documentai_v1_documentprocessorservice_processors_list]