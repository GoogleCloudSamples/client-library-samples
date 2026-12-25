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

# [START managedkafka_v1_managedschemaregistry_version_create]
import sys

import google.api_core.exceptions
from google.cloud import managedkafka_schemaregistry_v1

client = managedkafka_schemaregistry_v1.ManagedSchemaRegistryClient()


def create_version(
    project_id: str,
    location_id: str,
    schema_registry_id: str,
    subject_id: str,
) -> None:
    """Creates a new schema version under a subject.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the schema registry is located (for example, 'us-central1').
        schema_registry_id: The identifier of the schema registry instance (for example, 'example-schemaregistry-id').
        subject_id: The identifier of the subject under which the schema is registered (for example, 'example-subject-id').
    """
    schema = '{"type":"record","name":"User","fields":[{"name":"name","type":"string"}]}'
    parent = (
        f"projects/{project_id}/locations/{location_id}/"
        f"schemaRegistries/{schema_registry_id}/subjects/{subject_id}"
    )

    request = managedkafka_schemaregistry_v1.CreateVersionRequest(
        parent=parent,
        schema=schema,
        schema_type=managedkafka_schemaregistry_v1.Schema.SchemaType.AVRO,
    )

    try:
        response = client.create_version(request=request)
        print(f"Created version with schema ID: {response.id}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: create_version failed for project_id={project_id} "
            f"location_id={location_id} schema_registry_id={schema_registry_id} "
            f"subject_id={subject_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END managedkafka_v1_managedschemaregistry_version_create]