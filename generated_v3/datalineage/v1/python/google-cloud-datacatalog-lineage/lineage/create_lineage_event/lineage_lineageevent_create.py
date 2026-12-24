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

# [START datalineage_v1_lineage_lineageevent_create]
import datetime
import sys

import google.api_core.exceptions
from google.cloud import datacatalog_lineage_v1

client = datacatalog_lineage_v1.LineageClient()


def create_lineage_event(
    project_id: str, location_id: str, process_id: str, run_id: str
) -> None:
    """Use the create_lineage_event method

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or location ID.
        process_id: The ID of the lineage process.
        run_id: The ID of the lineage run.
    """
    lineage_event = datacatalog_lineage_v1.LineageEvent(
        start_time=datetime.datetime.now(datetime.timezone.utc)
    )
    parent = f"projects/{project_id}/locations/{location_id}/processes/{process_id}/runs/{run_id}"

    try:
        response = client.create_lineage_event(
            parent=parent, lineage_event=lineage_event
        )
        print(f"Created lineage event: {response.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Verify that the parent lineage run exists and that the identifiers are correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: CreateLineageEvent failed for run {run_id} in process {process_id}, location {location_id}, project {project_id}: {e}",
            file=sys.stderr,
        )
# [END datalineage_v1_lineage_lineageevent_create]