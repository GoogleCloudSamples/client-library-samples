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

# [START documentai_v1_documentprocessorservice_processortypes_list]
import sys

import google.api_core.exceptions
from google.cloud import documentai_v1

client = documentai_v1.DocumentProcessorServiceClient()


def list_processor_types(project_id: str, location_id: str) -> None:
    """Lists processor types supported by Document AI for a project and location.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location where Document AI processor
          types are supported, such as 'us' or 'eu'.
    """
    parent = f"projects/{project_id}/locations/{location_id}"

    request = documentai_v1.ListProcessorTypesRequest(
        parent=parent,
    )

    try:
        response = client.list_processor_types(request=request)
        for processor_type in response:
            print(f"Processor type: {processor_type.type_}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: ListProcessorTypes failed for project {project_id} in location {location_id}: {e}",
            file=sys.stderr,
        )
# [END documentai_v1_documentprocessorservice_processortypes_list]