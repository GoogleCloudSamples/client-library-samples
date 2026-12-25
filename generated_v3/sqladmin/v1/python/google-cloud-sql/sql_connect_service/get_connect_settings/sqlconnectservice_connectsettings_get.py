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

# [START sqladmin_v1_sqlconnectservice_connectsettings_get]
import sys

from googleapiclient import discovery
from googleapiclient.errors import HttpError


class _SqlConnectRestClient:
    def __init__(self) -> None:
        self._service = discovery.build("sqladmin", "v1")

    def get_connect_settings(self, project_id: str, instance_id: str) -> dict:
        return (
            self._service.connect()
            .get(project=str(project_id), instance=instance_id)
            .execute()
        )


def get_connect_settings(project_id: str, instance_id: str) -> None:
    """Retrieves connect settings for a Cloud SQL instance.

    Args:
        project_id: The Google Cloud project ID containing the Cloud SQL instance.
        instance_id: The Cloud SQL instance ID, excluding the project ID.
    """
    client = _SqlConnectRestClient()

    try:
        response = client.get_connect_settings(project_id, instance_id)
        print(f"Region: {response.get('region')}")
        print(f"Database version: {response.get('databaseVersion')}")
        for ip in response.get("ipAddresses", []):
            print(f"IP address: {ip.get('ipAddress')}")
    except HttpError as e:
        print(
            f"error: failed to get connect settings for project_id={project_id} instance_id={instance_id}: {e}",
            file=sys.stderr,
        )
        raise


# [END sqladmin_v1_sqlconnectservice_connectsettings_get]