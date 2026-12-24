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

# [START alloydb_v1alpha_alloydbadmin_instances_list]
import sys

import google.api_core.exceptions
from google.cloud import alloydb_v1alpha

client = alloydb_v1alpha.AlloyDBAdminClient()


def list_instances(project_id: str, location_id: str, cluster_id: str) -> None:
    """Lists AlloyDB instances within a cluster.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the AlloyDB cluster resides (for example, 'us-central1').
        cluster_id: The identifier of the AlloyDB cluster whose instances are listed (for example, 'example-cluster').
    """
    parent = f"projects/{project_id}/locations/{location_id}/clusters/{cluster_id}"

    try:
        request = alloydb_v1alpha.ListInstancesRequest(parent=parent)
        instances = client.list_instances(request=request)

        print(f"Instances in cluster '{cluster_id}':")
        for instance in instances:
            print(f"- Name: {instance.name}")
            print(f"  Instance Type: {instance.instance_type.name}")
            print(f"  State: {instance.state.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to list AlloyDB instances for project_id={project_id!r}, "
            f"location_id={location_id!r}, cluster_id={cluster_id!r}: {error}",
            file=sys.stderr,
        )
        raise
# [END alloydb_v1alpha_alloydbadmin_instances_list]