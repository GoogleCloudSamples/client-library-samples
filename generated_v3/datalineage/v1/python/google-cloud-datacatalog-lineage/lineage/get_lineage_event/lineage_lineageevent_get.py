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

# [START datalineage_v1_lineage_lineageevent_get]
import sys

import google.api_core.exceptions
from google.cloud import datacatalog_lineage_v1

client = datacatalog_lineage_v1.LineageClient()


def get_lineage_event(
    project_id: str,
    location_id: str,
    process_id: str,
    run_id: str,
    lineage_event_id: str,
) -> None:
    """Use the get_lineage_event method.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or location of the lineage event.
        process_id: The ID of the lineage process.
        run_id: The ID of the lineage run.
        lineage_event_id: The ID of the lineage event.
    """
    name = client.lineage_event_path(
        project_id, location_id, process_id, run_id, lineage_event_id
    )

    try:
        response = client.get_lineage_event(name=name)
        print(f"Retrieved lineage event: {response.name}")
        print(f"Start time: {response.start_time}")
        print(f"End time: {response.end_time}")
    except google.api_core.exceptions.NotFound as exc:
        print(
            f"Error: Check that the resource exists and the ID is correct: {exc}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"Error: GetLineageEvent request failed for event {lineage_event_id} "
            f"under run {run_id}, process {process_id}, project {project_id}, "
            f"location {location_id}: {exc}",
            file=sys.stderr,
        )
# [END datalineage_v1_lineage_lineageevent_get]