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

# [START alloydb_v1beta_alloydbadmin_instance_update]
import sys

import google.api_core.exceptions
import google.api_core.retry
from google.cloud import alloydb_v1beta
from google.protobuf import field_mask_pb2

client = alloydb_v1beta.AlloyDBAdminClient()


def update_instance(
    project_id: str, location_id: str, cluster_id: str, instance_id: str
) -> None:
    """Updates the display name of an AlloyDB instance.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the instance is located.
        cluster_id: The ID of the parent AlloyDB cluster.
        instance_id: The ID of the AlloyDB instance to update.
    """
    instance_name = (
        f"projects/{project_id}/locations/{location_id}/"
        f"clusters/{cluster_id}/instances/{instance_id}"
    )

    instance = alloydb_v1beta.Instance(
        name=instance_name,
        display_name="example-updated-display-name",
    )
    update_mask = field_mask_pb2.FieldMask(paths=["display_name"])
    retry_policy = google.api_core.retry.Retry(
        predicate=google.api_core.retry.if_exception_type(
            google.api_core.exceptions.Aborted
        ),
        initial=5.0,
        maximum=30.0,
        multiplier=2.0,
        deadline=180.0,
    )

    try:
        operation = client.update_instance(
            instance=instance,
            update_mask=update_mask,
            retry=retry_policy,
        )
        response = operation.result()
        print(f"Updated instance: {response.name}")
        print(f"Display name: {response.display_name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to update instance project_id={project_id} "
            f"location_id={location_id} cluster_id={cluster_id} "
            f"instance_id={instance_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END alloydb_v1beta_alloydbadmin_instance_update]