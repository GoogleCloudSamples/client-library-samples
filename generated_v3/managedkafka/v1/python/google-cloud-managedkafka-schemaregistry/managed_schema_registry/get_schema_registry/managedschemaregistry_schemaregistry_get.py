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

# [START managedkafka_v1_managedschemaregistry_schemaregistry_get]
import sys

import google.api_core.exceptions
from google.cloud import managedkafka_schemaregistry_v1

client = managedkafka_schemaregistry_v1.ManagedSchemaRegistryClient()


def get_schema_registry(
    project_id: str, location_id: str, schema_registry_id: str
) -> None:
    """Retrieve a Managed Kafka Schema Registry.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the service is located (for example, 'us-central1').
        schema_registry_id: ID of the SchemaRegistry (for example, 'example-schemaregistry-id').
    """
    name = f"projects/{project_id}/locations/{location_id}/schemaRegistries/{schema_registry_id}"

    try:
        response = client.get_schema_registry(name=name)
        print(f"Retrieved Schema Registry: {response.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to get schema registry {schema_registry_id} in projects/{project_id}/locations/{location_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END managedkafka_v1_managedschemaregistry_schemaregistry_get]