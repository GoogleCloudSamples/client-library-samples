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

# [START websecurityscanner_v1alpha_websecurityscanner_scanruns_list]
import sys

import google.api_core.exceptions
from google.cloud import websecurityscanner_v1alpha

client = websecurityscanner_v1alpha.WebSecurityScannerClient()


def list_scan_runs(project_id: str, scan_config_id: str) -> None:
    """Lists scan runs for a scan configuration.

    Args:
        project_id: The Google Cloud project ID.
        scan_config_id: The server-generated ID of the scan config, obtainable from an existing scan config.
    """
    parent = f"projects/{project_id}/scanConfigs/{scan_config_id}"

    try:
        response = client.list_scan_runs(parent=parent)
        for scan_run in response:
            print(f"Scan run name: {scan_run.name}")
            print(f"Execution state: {scan_run.execution_state}")
            print(f"Result state: {scan_run.result_state}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: ListScanRuns request failed for scan config {scan_config_id} in project {project_id}: {e}",
            file=sys.stderr,
        )
# [END websecurityscanner_v1alpha_websecurityscanner_scanruns_list]