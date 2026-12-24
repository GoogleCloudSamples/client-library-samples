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

# [START alloydb_v1_alloydbadmin_connectioninfo_get]
import sys

import google.api_core.exceptions
from google.cloud import alloydb_v1

client = alloydb_v1.AlloyDBAdminClient()


def get_connection_info(
    project_id: str, location_id: str, cluster_id: str, instance_id: str
) -> None:
    """Gets connection information for an AlloyDB instance.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the service is located (for example, 'us-central1').
        cluster_id: The ID of the AlloyDB cluster (for example, 'example-cluster').
        instance_id: The ID of the AlloyDB instance (for example, 'example-instance').
    """
    parent = (
        f"projects/{project_id}/locations/{location_id}/clusters/{cluster_id}"
        f"/instances/{instance_id}"
    )

    request = alloydb_v1.GetConnectionInfoRequest(parent=parent)

    try:
        response = client.get_connection_info(request=request)
        print(f"IP address: {response.ip_address}")
        print(f"Instance UID: {response.instance_uid}")
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"error: get_connection_info failed for project_id={project_id} "
            f"location_id={location_id} cluster_id={cluster_id} "
            f"instance_id={instance_id}: {exc}",
            file=sys.stderr,
        )
        raise
# [END alloydb_v1_alloydbadmin_connectioninfo_get]