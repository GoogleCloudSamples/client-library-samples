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

# [START alloydb_v1beta_alloydbadmin_connectioninfo_get]
import sys

import google.api_core.exceptions
from google.cloud import alloydb_v1beta

client = alloydb_v1beta.AlloyDBAdminClient()


def get_connection_info(
    project_id: str, location_id: str, cluster_id: str, instance_id: str
) -> None:
    """Retrieve connection information for an AlloyDB instance.

    Args:
        project_id: Google Cloud project ID (for example, 'example-project-id').
        location_id: Google Cloud region where the AlloyDB cluster resides (for example, 'us-central1').
        cluster_id: Identifier of the AlloyDB cluster (for example, 'example-cluster-id').
        instance_id: Identifier of the AlloyDB instance (for example, 'example-instance-id').
    """
    parent = (
        f"projects/{project_id}/locations/{location_id}/clusters/{cluster_id}/"
        f"instances/{instance_id}"
    )

    try:
        response = client.get_connection_info(parent=parent)
        print(f"IP address: {response.ip_address}")
        print(f"Instance UID: {response.instance_uid}")
    except google.api_core.exceptions.GoogleAPICallError as err:
        print(
            f"error: failed to get connection info for project={project_id} "
            f"location={location_id} cluster={cluster_id} instance={instance_id}: {err}",
            file=sys.stderr,
        )
        raise
# [END alloydb_v1beta_alloydbadmin_connectioninfo_get]