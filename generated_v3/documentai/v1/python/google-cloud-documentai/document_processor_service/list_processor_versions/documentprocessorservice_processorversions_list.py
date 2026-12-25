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

# [START documentai_v1_documentprocessorservice_processorversions_list]
import sys

import google.api_core.exceptions
from google.cloud import documentai_v1

client = documentai_v1.DocumentProcessorServiceClient()


def list_processor_versions(
    project_id: str, location_id: str, processor_id: str
) -> None:
    """Lists all processor versions for a specified processor.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location where the processor is hosted.
        processor_id: The server-generated ID of the processor.
    """
    parent = (
        f"projects/{project_id}/locations/{location_id}/processors/{processor_id}"
    )

    try:
        response = client.list_processor_versions(parent=parent)

        for processor_version in response:
            print(f"Processor version: {processor_version.name}")
            print(f"Display name: {processor_version.display_name}")
            print(f"State: {processor_version.state.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the processor exists and that the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            "Error: ListProcessorVersions request failed for processor"
            f" {processor_id} at location {location_id} in project"
            f" {project_id}: {e}",
            file=sys.stderr,
        )
# [END documentai_v1_documentprocessorservice_processorversions_list]