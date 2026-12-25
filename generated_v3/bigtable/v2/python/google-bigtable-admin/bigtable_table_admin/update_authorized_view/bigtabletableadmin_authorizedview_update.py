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

# [START bigtable_v2_bigtabletableadmin_authorizedview_update]
import sys

import google.api_core.exceptions
from google.cloud import bigtable_admin_v2
from google.protobuf import field_mask_pb2

client = bigtable_admin_v2.BigtableTableAdminClient()


def update_authorized_view(
    project_id: str, instance_id: str, table_id: str, authorized_view_id: str
) -> None:
    """Updates an authorized view in a Cloud Bigtable table.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        instance_id: ID of the instance (for example, 'example-instance-id').
        table_id: ID of the table (for example, 'example-table-id').
        authorized_view_id: ID of the authorized view to update (for example, 'example-authorized-view-id').
    """
    authorized_view = bigtable_admin_v2.AuthorizedView(
        name=client.authorized_view_path(
            project_id, instance_id, table_id, authorized_view_id
        ),
        deletion_protection=True,
    )
    update_mask = field_mask_pb2.FieldMask(paths=["deletion_protection"])

    try:
        operation = client.update_authorized_view(
            authorized_view=authorized_view,
            update_mask=update_mask,
        )
        response = operation.result()
        print(f"Updated authorized view: {response.name}")
        print(f"Deletion protection: {response.deletion_protection}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to update authorized view {authorized_view_id} in table {table_id} "
            f"(instance={instance_id}, project={project_id}): {e}",
            file=sys.stderr,
        )
        raise
# [END bigtable_v2_bigtabletableadmin_authorizedview_update]