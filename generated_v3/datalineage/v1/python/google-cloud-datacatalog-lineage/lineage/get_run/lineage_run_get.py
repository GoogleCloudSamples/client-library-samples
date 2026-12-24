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

# [START datalineage_v1_lineage_run_get]
import sys

import google.api_core.exceptions
from google.cloud import datacatalog_lineage_v1

client = datacatalog_lineage_v1.LineageClient()


def get_run(project_id: str, location_id: str, process_id: str, run_id: str) -> None:
    """Retrieve an existing lineage run.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region for the lineage resources.
        process_id: The ID of the parent lineage process.
        run_id: The ID of the lineage run to retrieve.
    """
    name = f"projects/{project_id}/locations/{location_id}/processes/{process_id}/runs/{run_id}"

    try:
        response = client.get_run(name=name)
        print(f"Retrieved run: {response.name}")
        print(f"Run state: {response.state.name}")
    except google.api_core.exceptions.NotFound as exc:
        print(
            f"Error: Check that the resource exists and the ID is correct: {exc}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"Error: GetRun request failed for run {run_id} in process {process_id}, project {project_id}, location {location_id}: {exc}",
            file=sys.stderr,
        )
# [END datalineage_v1_lineage_run_get]