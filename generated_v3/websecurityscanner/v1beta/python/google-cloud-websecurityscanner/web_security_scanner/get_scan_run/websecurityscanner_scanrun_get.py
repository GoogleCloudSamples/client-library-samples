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

# [START websecurityscanner_v1beta_websecurityscanner_scanrun_get]
import sys

import google.api_core.exceptions
from google.cloud import websecurityscanner_v1beta

client = websecurityscanner_v1beta.WebSecurityScannerClient()


def get_scan_run(project_id: str, scan_config_id: str, scan_run_id: str) -> None:
    """Retrieve the specified ScanRun.

    Args:
        project_id: The Google Cloud project ID.
        scan_config_id: The server-generated ID of the ScanConfig.
        scan_run_id: The server-generated ID of the ScanRun.
    """
    name = f"projects/{project_id}/scanConfigs/{scan_config_id}/scanRuns/{scan_run_id}"

    try:
        response = client.get_scan_run(name=name)
        print(f"Retrieved scan run: {response.name}")
        print(f"Execution state: {response.execution_state.name}")
        print(f"Result state: {response.result_state.name}")
        print(f"URLs crawled count: {response.urls_crawled_count}")
        print(f"URLs tested count: {response.urls_tested_count}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"error: scan run not found for project_id={project_id} scan_config_id={scan_config_id} scan_run_id={scan_run_id}: {e}",
            file=sys.stderr,
        )
        raise
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to get scan run for project_id={project_id} scan_config_id={scan_config_id} scan_run_id={scan_run_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END websecurityscanner_v1beta_websecurityscanner_scanrun_get]