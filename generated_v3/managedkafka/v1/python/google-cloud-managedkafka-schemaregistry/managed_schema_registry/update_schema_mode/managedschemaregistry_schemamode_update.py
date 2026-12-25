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

# [START managedkafka_v1_managedschemaregistry_schemamode_update]
import sys

import google.api_core.exceptions
from google.cloud import managedkafka_schemaregistry_v1

client = managedkafka_schemaregistry_v1.ManagedSchemaRegistryClient()


def update_schema_mode(
    project_id: str,
    location_id: str,
    schema_registry_id: str,
    subject_id: str,
) -> None:
    """Use the update_schema_mode method to update the mode of a schema subject.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the schema registry is hosted (for example, 'us-central1').
        schema_registry_id: The ID of the schema registry instance (for example, 'example-schemaregistry-id').
        subject_id: The ID or name of the schema subject (for example, 'example-subject-id').
    """
    name = (
        f"projects/{project_id}/locations/{location_id}/"
        f"schemaRegistries/{schema_registry_id}/mode/{subject_id}"
    )
    mode = managedkafka_schemaregistry_v1.SchemaMode.ModeType.READONLY

    request = managedkafka_schemaregistry_v1.UpdateSchemaModeRequest(
        name=name,
        mode=mode,
    )

    try:
        response = client.update_schema_mode(request=request)
        print(f"Updated schema mode: {name}")
        print(f"Current mode: {response.mode.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to update schema mode for project_id={project_id} "
            f"location_id={location_id} schema_registry_id={schema_registry_id} "
            f"subject_id={subject_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END managedkafka_v1_managedschemaregistry_schemamode_update]