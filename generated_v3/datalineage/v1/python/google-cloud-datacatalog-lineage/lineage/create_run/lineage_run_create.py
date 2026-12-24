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

# [START datalineage_v1_lineage_run_create]
import sys

import google.api_core.exceptions
from google.cloud import datacatalog_lineage_v1
from google.protobuf import timestamp_pb2

client = datacatalog_lineage_v1.LineageClient()


def create_run(project_id: str, location_id: str, process_id: str) -> None:
    """Creates a run for a Lineage process.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or location for the Lineage process.
        process_id: The ID of the parent Lineage process.
    """
    parent = f"projects/{project_id}/locations/{location_id}/processes/{process_id}"

    start_time = timestamp_pb2.Timestamp()
    start_time.GetCurrentTime()

    run = datacatalog_lineage_v1.Run(
        display_name="example-run",
        state=datacatalog_lineage_v1.Run.State.STARTED,
        start_time=start_time,
    )

    try:
        response = client.create_run(parent=parent, run=run)
        print(f"Created Lineage run: {response.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the parent process exists and the identifiers are correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: CreateRun request failed for process {process_id} in location {location_id} and project {project_id}: {e}",
            file=sys.stderr,
        )
# [END datalineage_v1_lineage_run_create]