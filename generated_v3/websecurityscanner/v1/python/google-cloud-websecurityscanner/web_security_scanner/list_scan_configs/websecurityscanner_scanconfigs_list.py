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

# [START websecurityscanner_v1_websecurityscanner_scanconfigs_list]
import sys

import google.api_core.exceptions
from google.cloud import websecurityscanner_v1

client = websecurityscanner_v1.WebSecurityScannerClient()


def list_scan_configs(project_id: str) -> None:
    """Lists Web Security Scanner configurations for a project.

    Args:
        project_id: The Google Cloud project ID from which to list scan configurations.
    """
    parent = f"projects/{project_id}"
    request = websecurityscanner_v1.ListScanConfigsRequest(parent=parent)

    try:
        response = client.list_scan_configs(request=request)
        for scan_config in response:
            print(f"Name: {scan_config.name}")
            print(f"Display name: {scan_config.display_name}")
            print(f"Starting URLs: {scan_config.starting_urls}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to list scan configs for project_id={project_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END websecurityscanner_v1_websecurityscanner_scanconfigs_list]