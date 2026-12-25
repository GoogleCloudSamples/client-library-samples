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

# [START bigtable_v2_bigtabletableadmin_iampolicy_get]
import sys

import google.api_core.exceptions
from google.cloud import bigtable_admin_v2


def get_iam_policy(project_id: str, instance_id: str, table_id: str) -> None:
    """Retrieve the IAM policy for a Bigtable table.

    Args:
        project_id: The Google Cloud project ID.
        instance_id: The ID of the Bigtable instance containing the table.
        table_id: The ID of the Bigtable table whose IAM policy is being requested.
    """
    client = bigtable_admin_v2.BigtableTableAdminClient()
    resource = f"projects/{project_id}/instances/{instance_id}/tables/{table_id}"

    try:
        response = client.get_iam_policy(resource=resource)
        print(f"Policy version: {response.version}")
        for binding in response.bindings:
            print(f"Role: {binding.role}, Members: {list(binding.members)}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to get IAM policy for project_id={project_id} "
            f"instance_id={instance_id} table_id={table_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END bigtable_v2_bigtabletableadmin_iampolicy_get]