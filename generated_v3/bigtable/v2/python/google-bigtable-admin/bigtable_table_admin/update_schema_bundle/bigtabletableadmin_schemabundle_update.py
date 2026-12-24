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

# [START bigtable_v2_bigtabletableadmin_schemabundle_update]
import sys

import google.api_core.exceptions
from google.cloud import bigtable_admin_v2
from google.protobuf import descriptor_pb2
from google.protobuf import field_mask_pb2

client = bigtable_admin_v2.BaseBigtableTableAdminClient()


def update_schema_bundle(
    project_id: str, instance_id: str, table_id: str, schema_bundle_id: str
) -> None:
    """Update a schema bundle for a Cloud Bigtable table.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        instance_id: ID of the Instance (for example, 'example-instance-id').
        table_id: ID of the Table (for example, 'example-table-id').
        schema_bundle_id: ID of the SchemaBundle (for example, 'example-schemabundle-id').
    """
    file_descriptor_set = descriptor_pb2.FileDescriptorSet()
    file_proto = file_descriptor_set.file.add()
    file_proto.name = "schema.proto"
    file_proto.package = "example"
    file_proto.syntax = "proto3"
    message = file_proto.message_type.add()
    message.name = "Record"
    id_field = message.field.add()
    id_field.name = "id"
    id_field.number = 1
    id_field.label = descriptor_pb2.FieldDescriptorProto.LABEL_OPTIONAL
    id_field.type = descriptor_pb2.FieldDescriptorProto.TYPE_STRING
    id_field.json_name = "id"
    value_field = message.field.add()
    value_field.name = "value"
    value_field.number = 2
    value_field.label = descriptor_pb2.FieldDescriptorProto.LABEL_OPTIONAL
    value_field.type = descriptor_pb2.FieldDescriptorProto.TYPE_STRING
    value_field.json_name = "value"

    schema_bundle = bigtable_admin_v2.SchemaBundle(
        name=(
            f"projects/{project_id}/instances/{instance_id}/tables/{table_id}"
            f"/schemaBundles/{schema_bundle_id}"
        ),
        proto_schema=bigtable_admin_v2.ProtoSchema(
            proto_descriptors=file_descriptor_set.SerializeToString(),
        ),
    )
    update_mask = field_mask_pb2.FieldMask(paths=["proto_schema"])

    try:
        operation = client.update_schema_bundle(
            schema_bundle=schema_bundle,
            update_mask=update_mask,
        )
        response = operation.result()
        print(f"Updated schema bundle: {response.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to update schema bundle {schema_bundle_id} in table {table_id} "
            f"(instance={instance_id}, project={project_id}): {e}",
            file=sys.stderr,
        )
        raise
# [END bigtable_v2_bigtabletableadmin_schemabundle_update]