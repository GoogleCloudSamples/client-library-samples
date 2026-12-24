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

# [START alloydb_v1beta_alloydbadmin_instance_get]
import sys

import google.api_core.exceptions
from google.cloud import alloydb_v1beta

client = alloydb_v1beta.AlloyDBAdminClient()


def get_instance(
    project_id: str, location_id: str, cluster_id: str, instance_id: str
) -> None:
    """Retrieve details of an AlloyDB instance.

    Args:
        project_id: The Google Cloud project ID where the cluster resides.
        location_id: The Google Cloud region where the instance is hosted.
        cluster_id: The identifier of the AlloyDB cluster.
        instance_id: The identifier of the AlloyDB instance to retrieve.
    """
    name = (
        f"projects/{project_id}/locations/{location_id}"
        f"/clusters/{cluster_id}/instances/{instance_id}"
    )

    try:
        response = client.get_instance(name=name)
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to get AlloyDB instance "
            f"(project_id={project_id}, location_id={location_id}, "
            f"cluster_id={cluster_id}, instance_id={instance_id}): {e}",
            file=sys.stderr,
        )
        raise

    print(f"Instance Name: {response.name}")
    print(f"Display Name: {response.display_name}")
    print(f"Create Time: {response.create_time}")
    print(f"Instance Type: {response.instance_type.name}")
    print(f"IP Address: {response.ip_address}")
    print(f"State: {response.state.name}")
# [END alloydb_v1beta_alloydbadmin_instance_get]