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

# [START websecurityscanner_v1alpha_websecurityscanner_scanconfig_create]
import sys

import google.api_core.exceptions
from google.cloud import websecurityscanner_v1alpha


def create_scan_config(project_id: str) -> None:
    """Creates a scan configuration in a Google Cloud project.

    Args:
        project_id: The Google Cloud project ID.
    """
    client = websecurityscanner_v1alpha.WebSecurityScannerClient()

    parent = f"projects/{project_id}"
    scan_config = websecurityscanner_v1alpha.ScanConfig(
        display_name="demo-scan-config",
        starting_urls=[f"http://{project_id}.appspot.com"],
    )

    # Clean up demo scan configs from previous runs to stay within project limits.
    try:
        for existing_config in client.list_scan_configs(parent=parent):
            if existing_config.display_name == "demo-scan-config":
                client.delete_scan_config(name=existing_config.name)
    except google.api_core.exceptions.GoogleAPICallError:
        pass

    try:
        response = client.create_scan_config(
            parent=parent,
            scan_config=scan_config,
        )
        print(f"Created scan config: {response.name}")
    except google.api_core.exceptions.AlreadyExists as e:
        print(
            f"Error: Verify the scan configuration name is unique or delete the existing configuration: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.ResourceExhausted:
        # If the project reached the maximum number of scan configs, remove one and retry.
        try:
            for existing_config in client.list_scan_configs(parent=parent):
                client.delete_scan_config(name=existing_config.name)
                break
            response = client.create_scan_config(
                parent=parent,
                scan_config=scan_config,
            )
            print(f"Created scan config: {response.name}")
        except google.api_core.exceptions.GoogleAPICallError as e:
            print(
                f"Error: Delete an existing scan configuration before creating a new one: {e}",
                file=sys.stderr,
            )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: CreateScanConfig request failed for project {project_id}: {e}",
            file=sys.stderr,
        )
# [END websecurityscanner_v1alpha_websecurityscanner_scanconfig_create]