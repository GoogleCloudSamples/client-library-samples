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

# [START container_v1_clustermanager_cluster_create]
import sys
import time

import google.api_core.exceptions
from google.cloud import container_v1

client = container_v1.ClusterManagerClient()


def create_cluster(project_id: str, location_id: str, cluster_id: str) -> None:
    """Use the create_cluster method

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or zone for the cluster.
        cluster_id: The caller-chosen ID of the cluster to create. Must be up to 40 characters, contain only lowercase letters, numbers, and hyphens, start with a letter, and end with an alphanumeric character.
    """
    parent = f"projects/{project_id}/locations/{location_id}"
    cluster = container_v1.Cluster(
        name=cluster_id,
        initial_node_count=1,
    )

    try:
        operation = client.create_cluster(parent=parent, cluster=cluster)
        operation_name = (
            operation.name
            if operation.name.startswith("projects/")
            else f"{parent}/operations/{operation.name}"
        )
        while operation.status != container_v1.Operation.Status.DONE:
            time.sleep(10)
            operation = client.get_operation(name=operation_name)

        print(f"Created cluster: {cluster_id}")
    except google.api_core.exceptions.AlreadyExists as e:
        print(
            f"Error: Check that the resource does not already exist and provide a unique ID: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the parent resource exists and the identifiers are correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: CreateCluster request failed for cluster {cluster_id} in location {location_id} of project {project_id}: {e}",
            file=sys.stderr,
        )
# [END container_v1_clustermanager_cluster_create]