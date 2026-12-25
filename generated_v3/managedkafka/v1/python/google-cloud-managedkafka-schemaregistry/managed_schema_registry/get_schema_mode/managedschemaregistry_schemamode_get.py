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

# [START managedkafka_v1_managedschemaregistry_schemamode_get]
import sys

import google.api_core.exceptions
from google.cloud import managedkafka_schemaregistry_v1

client = managedkafka_schemaregistry_v1.ManagedSchemaRegistryClient()


def get_schema_mode(
    project_id: str, location_id: str, schema_registry_id: str, subject_id: str
) -> None:
    """Retrieve the mode of a schema subject.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id')
        location_id: The Google Cloud region where the service is located (for
          example, 'us-central1')
        schema_registry_id: ID of the SchemaRegistry (for example,
          'example-schemaregistry-id')
        subject_id: ID of the Subject (for example, 'example-subject-id')
    """
    name = f"projects/{project_id}/locations/{location_id}/schemaRegistries/{schema_registry_id}/mode/{subject_id}"

    request = managedkafka_schemaregistry_v1.GetSchemaModeRequest(
        name=name,
    )

    try:
        response = client.get_schema_mode(request=request)
        print(f"Retrieved schema mode: {response.mode}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to retrieve schema mode for project={project_id}, "
            f"location={location_id}, schema_registry={schema_registry_id}, "
            f"subject={subject_id}: {error}",
            file=sys.stderr,
        )
        raise


# [END managedkafka_v1_managedschemaregistry_schemamode_get]