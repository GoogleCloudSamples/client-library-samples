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

# [START bigtable_v2_bigtabletableadmin_schemabundle_get]
import sys

import google.api_core.exceptions
from google.cloud import bigtable_admin_v2

client = bigtable_admin_v2.BaseBigtableTableAdminClient()


def get_schema_bundle(
    project_id: str, instance_id: str, table_id: str, schema_bundle_id: str
) -> None:
    """Retrieves a schema bundle from a Bigtable table.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        instance_id: The ID of the Bigtable instance containing the table and schema bundle.
        table_id: The ID of the Bigtable table containing the schema bundle.
        schema_bundle_id: The ID of the schema bundle to retrieve.
    """
    name = (
        f"projects/{project_id}/instances/{instance_id}"
        f"/tables/{table_id}/schemaBundles/{schema_bundle_id}"
    )

    try:
        response = client.get_schema_bundle(name=name)
        print(f"Retrieved schema bundle: {response.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to retrieve schema bundle {schema_bundle_id} "
            f"in table {table_id}, instance {instance_id}, project {project_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END bigtable_v2_bigtabletableadmin_schemabundle_get]