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

# [START datalineage_v1_lineage_lineageevent_delete]
import sys

import google.api_core.exceptions
from google.cloud import datacatalog_lineage_v1

client = datacatalog_lineage_v1.LineageClient()


def delete_lineage_event(
    project_id: str,
    location_id: str,
    process_id: str,
    run_id: str,
    lineage_event_id: str,
) -> None:
    """Deletes a lineage event.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or location for the lineage resources.
        process_id: The ID of the lineage process.
        run_id: The ID of the run within the process.
        lineage_event_id: The ID of the lineage event to delete.
    """
    name = (
        f"projects/{project_id}/locations/{location_id}/processes/{process_id}"
        f"/runs/{run_id}/lineageEvents/{lineage_event_id}"
    )

    try:
        client.delete_lineage_event(name=name)
        print(f"Deleted lineage event: {name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: DeleteLineageEvent request failed for lineage event {lineage_event_id} "
            f"in run {run_id}, process {process_id}, location {location_id}, project {project_id}: {e}",
            file=sys.stderr,
        )
# [END datalineage_v1_lineage_lineageevent_delete]