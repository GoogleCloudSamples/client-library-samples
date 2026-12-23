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

# [START datalineage_v1_lineage_process_update]
import sys

import google.api_core.exceptions
from google.cloud import datacatalog_lineage_v1
from google.protobuf import field_mask_pb2

client = datacatalog_lineage_v1.LineageClient()


def update_process(project_id: str, location_id: str, process_id: str) -> None:
    """Use the update_process method

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the lineage process is located.
        process_id: The identifier of the process to update. Sourced from an existing process created or listed in the project and location.
    """
    process_name = (
        f"projects/{project_id}/locations/{location_id}/processes/{process_id}"
    )
    process = datacatalog_lineage_v1.Process(
        name=process_name,
        display_name="updated_process_display_name",
    )
    update_mask = field_mask_pb2.FieldMask(paths=["display_name"])

    try:
        response = client.update_process(process=process, update_mask=update_mask)
        print(f"Updated process: {response.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: UpdateProcess request failed for process {process_id} in "
            f"project {project_id} and location {location_id}: {e}",
            file=sys.stderr,
        )
# [END datalineage_v1_lineage_process_update]