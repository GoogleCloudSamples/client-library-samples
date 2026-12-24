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

# [START bigtable_v2_bigtabletableadmin_schemabundle_create]
import sys

import google.api_core.exceptions
from google.cloud import bigtable_admin_v2


def create_schema_bundle(
    project_id: str, instance_id: str, table_id: str, schema_bundle_id: str
) -> None:
    """Creates a schema bundle for a Cloud Bigtable table.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        instance_id: The ID of an existing Cloud Bigtable instance (for example, 'example-instance').
        table_id: The ID of an existing Cloud Bigtable table within the instance (for example, 'example-table').
        schema_bundle_id: The client-assigned ID to use for the schema bundle (for example, 'example-schema-bundle').
    """
    client = bigtable_admin_v2.BigtableTableAdminClient()
    parent = f"projects/{project_id}/instances/{instance_id}/tables/{table_id}"

    json_schemas = [
        '{"type": "record", "name": "ExampleRecord", "fields":'
        ' [{"name": "id", "type": "string"}]}'
    ]
    avro_schema = bigtable_admin_v2.types.AvroSchema(json_schemas=json_schemas)
    schema_bundle = bigtable_admin_v2.types.SchemaBundle(avro_schema=avro_schema)

    try:
        operation = client.create_schema_bundle(
            parent=parent,
            schema_bundle_id=schema_bundle_id,
            schema_bundle=schema_bundle,
        )
        response = operation.result()
        print(f"Created schema bundle: {response.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to create schema bundle project_id={project_id}"
            f" instance_id={instance_id} table_id={table_id}"
            f" schema_bundle_id={schema_bundle_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END bigtable_v2_bigtabletableadmin_schemabundle_create]