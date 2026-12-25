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

# [START datalineage_v1_lineage_run_update]
import sys

import google.api_core.exceptions
from google.cloud import datacatalog_lineage_v1
from google.protobuf import field_mask_pb2, timestamp_pb2

client = datacatalog_lineage_v1.LineageClient()


def update_run(
    project_id: str, location_id: str, process_id: str, run_id: str
) -> None:
    """Updates a Lineage run.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the Lineage run is located.
        process_id: The ID of the parent Lineage process.
        run_id: The ID of the Lineage run to update.
    """
    start_time = timestamp_pb2.Timestamp()
    start_time.GetCurrentTime()

    run = datacatalog_lineage_v1.Run(
        name=(
            f"projects/{project_id}/locations/{location_id}"
            f"/processes/{process_id}/runs/{run_id}"
        ),
        display_name="updated-run-display-name",
        start_time=start_time,
    )
    update_mask = field_mask_pb2.FieldMask(paths=["display_name"])

    try:
        response = client.update_run(run=run, update_mask=update_mask)
        print(f"Updated run: {response.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            "Error: Verify that the process and run exist and the IDs are correct: "
            f"{e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: UpdateRun request failed for run {run_id} in process "
            f"{process_id}, project {project_id}, location {location_id}: {e}",
            file=sys.stderr,
        )
# [END datalineage_v1_lineage_run_update]