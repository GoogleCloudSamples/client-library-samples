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

# [START bigtable_v2_bigtableinstanceadmin_materializedview_update]
import sys

import google.api_core.exceptions
from google.cloud import bigtable_admin_v2
from google.protobuf import field_mask_pb2

client = bigtable_admin_v2.BigtableInstanceAdminClient()


def update_materialized_view(
    project_id: str, instance_id: str, materialized_view_id: str
) -> None:
    """Updates a Cloud Bigtable materialized view.

    Args:
        project_id: The Google Cloud project ID.
        instance_id: The caller-chosen identifier of the Bigtable instance.
        materialized_view_id: The caller-chosen identifier of the materialized view to update.
    """
    materialized_view_name = (
        f"projects/{project_id}/instances/{instance_id}/"
        f"materializedViews/{materialized_view_id}"
    )

    materialized_view = bigtable_admin_v2.MaterializedView(
        name=materialized_view_name,
        deletion_protection=True,
    )
    update_mask = field_mask_pb2.FieldMask(paths=["deletion_protection"])

    try:
        operation = client.update_materialized_view(
            materialized_view=materialized_view,
            update_mask=update_mask,
        )
        response = operation.result()
        print(f"Updated materialized view: {response.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: UpdateMaterializedView request failed for materialized view "
            f"{materialized_view_id} in instance {instance_id} in project {project_id}: {e}",
            file=sys.stderr,
        )
# [END bigtable_v2_bigtableinstanceadmin_materializedview_update]