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

# [START datalineage_v1_lineage_process_delete]
import sys

import google.api_core.exceptions
from google.cloud import datacatalog_lineage_v1

client = datacatalog_lineage_v1.LineageClient()


def delete_process(project_id: str, location_id: str, process_id: str) -> None:
    """Deletes an existing lineage process.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or location for the process.
        process_id: The identifier of the lineage process to delete.
    """
    name = f"projects/{project_id}/locations/{location_id}/processes/{process_id}"

    try:
        operation = client.delete_process(name=name)
        operation.result()
        print(f"Deleted lineage process: {name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the process exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: DeleteProcess request failed for process {process_id} "
            f"in location {location_id} and project {project_id}: {e}",
            file=sys.stderr,
        )
# [END datalineage_v1_lineage_process_delete]