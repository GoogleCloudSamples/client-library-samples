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

# [START alloydb_v1alpha_alloydbadmin_instance_create]
import sys

import google.api_core.exceptions
from google.cloud import alloydb_v1alpha

client = alloydb_v1alpha.AlloyDBAdminClient()


def create_instance(
    instance_id: str, project_id: str, location_id: str, cluster_id: str
) -> None:
    """Use the create_instance method.

    Args:
        instance_id: Caller-chosen identifier for the new AlloyDB instance (for
          example, 'example-instance'). Must begin with a lowercase letter, end
          with a lowercase letter or number, contain only lowercase letters,
          numbers, and hyphens, and be between 1 and 63 characters.
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the cluster is located (for
          example, 'us-central1').
        cluster_id: The ID of the parent AlloyDB cluster.
    """
    parent = client.cluster_path(project_id, location_id, cluster_id)

    instance = alloydb_v1alpha.Instance(
        instance_type=alloydb_v1alpha.Instance.InstanceType.PRIMARY,
        machine_config=alloydb_v1alpha.Instance.MachineConfig(cpu_count=2),
    )

    try:
        operation = client.create_instance(
            parent=parent,
            instance_id=instance_id,
            instance=instance,
        )
        response = operation.result()
        print(f"Created instance: {response.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to create instance {instance_id} in project {project_id}, "
            f"location {location_id}, cluster {cluster_id}: {e}",
            file=sys.stderr,
        )
        raise


# [END alloydb_v1alpha_alloydbadmin_instance_create]