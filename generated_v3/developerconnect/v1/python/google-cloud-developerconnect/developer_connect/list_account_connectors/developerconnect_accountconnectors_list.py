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

# [START developerconnect_v1_developerconnect_accountconnectors_list]
import sys

import google.api_core.exceptions
from google.cloud import developerconnect_v1

client = developerconnect_v1.DeveloperConnectClient()


def list_account_connectors(project_id: str, location_id: str) -> None:
    """List AccountConnectors in a specified project and location.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location ID (for example, 'global').
    """
    parent = f"projects/{project_id}/locations/{location_id}"

    try:
        response = client.list_account_connectors(parent=parent)
        count = 0
        for account_connector in response:
            print(f"Account Connector name: {account_connector.name}")
            count += 1
        if count == 0:
            print(f"No account connectors found in {parent}.")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to list account connectors for project_id={project_id}, location_id={location_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END developerconnect_v1_developerconnect_accountconnectors_list]