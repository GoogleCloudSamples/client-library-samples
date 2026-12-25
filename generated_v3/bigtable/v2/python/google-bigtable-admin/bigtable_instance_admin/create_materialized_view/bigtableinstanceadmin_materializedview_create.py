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

# [START bigtable_v2_bigtableinstanceadmin_materializedview_create]
import sys

import google.api_core.exceptions
from google.cloud import bigtable_admin_v2 as bigtable_v2

client = bigtable_v2.BigtableInstanceAdminClient()


def create_materialized_view(
    project_id: str, instance_id: str, materialized_view_id: str
) -> None:
    """Creates a materialized view in an existing Cloud Bigtable instance.

    Args:
        project_id: The Google Cloud project ID.
        instance_id: The ID of the existing Bigtable instance.
        materialized_view_id: The caller-chosen ID for the new materialized view.
    """
    parent = f"projects/{project_id}/instances/{instance_id}"
    materialized_view = bigtable_v2.MaterializedView(
        query="SELECT _key, COUNT(*) AS count FROM `example-table` GROUP BY _key",
        deletion_protection=False,
    )

    try:
        operation = client.create_materialized_view(
            parent=parent,
            materialized_view_id=materialized_view_id,
            materialized_view=materialized_view,
        )
        response = operation.result()
        print(f"Created materialized view: {response.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to create materialized view '{materialized_view_id}' in project '{project_id}', instance '{instance_id}': {e}",
            file=sys.stderr,
        )
        raise
# [END bigtable_v2_bigtableinstanceadmin_materializedview_create]