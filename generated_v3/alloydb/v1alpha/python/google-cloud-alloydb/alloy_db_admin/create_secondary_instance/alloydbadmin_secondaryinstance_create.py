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

# [START alloydb_v1alpha_alloydbadmin_secondaryinstance_create]
import sys

import google.api_core.exceptions
from google.cloud import alloydb_v1alpha

client = alloydb_v1alpha.AlloyDBAdminClient()


def create_secondary_instance(
    instance_id: str, project_id: str, location_id: str, cluster_id: str
) -> None:
    """Creates a secondary AlloyDB instance in an existing secondary cluster.

    Args:
        instance_id: Caller-chosen ID of the new secondary instance. Must start with a lowercase letter, contain 1 to 63 lowercase letters, numbers, or hyphens, and end with a lowercase letter or number.
        project_id: Google Cloud project ID.
        location_id: Google Cloud region where the secondary cluster is located, for example, 'us-central1'.
        cluster_id: ID of the existing secondary AlloyDB cluster.
    """
    parent = f"projects/{project_id}/locations/{location_id}/clusters/{cluster_id}"
    instance = alloydb_v1alpha.Instance(
        instance_type=alloydb_v1alpha.Instance.InstanceType.SECONDARY,
    )

    try:
        operation = client.create_secondary_instance(
            parent=parent,
            instance_id=instance_id,
            instance=instance,
        )
        response = operation.result()
        print(f"Created secondary instance: {response.name}")
        print(f"Creation Date: {response.create_time}")
        if response.display_name:
            print(f"Display Name: {response.display_name}")
        print(f"Availability Type: {response.availability_type.name}")
        print(f"Instance Type: {response.instance_type.name}")
        print(f"State: {response.state.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to create secondary instance {instance_id} in cluster {cluster_id} "
            f"(project={project_id}, location={location_id}): {e}",
            file=sys.stderr,
        )
        raise
# [END alloydb_v1alpha_alloydbadmin_secondaryinstance_create]