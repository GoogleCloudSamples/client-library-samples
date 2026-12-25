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

# [START datalineage_v1_lineage_processes_list]
import sys

import google.api_core.exceptions
from google.cloud import datacatalog_lineage_v1

client = datacatalog_lineage_v1.LineageClient()


def list_processes(project_id: str, location_id: str) -> None:
    """Use the list_processes method to retrieve lineage processes.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or location.
    """
    parent = f"projects/{project_id}/locations/{location_id}"

    request = datacatalog_lineage_v1.ListProcessesRequest(parent=parent)

    try:
        page_result = client.list_processes(request=request)
        for process in page_result:
            print(f"Process name: {process.name}")
            print(f"Display name: {process.display_name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the project and location exist and the identifiers are correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: ListProcesses request failed for parent {parent} in project {project_id} and location {location_id}: {e}",
            file=sys.stderr,
        )
# [END datalineage_v1_lineage_processes_list]