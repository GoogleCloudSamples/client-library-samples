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

# [START managedkafka_v1_managedschemaregistry_schemaregistry_create]
import sys

import google.api_core.exceptions

try:
    from google.cloud.managedkafka import schemaregistry_v1
except ImportError:
    try:
        from google.cloud.managedkafka.schemaregistry import (
            v1 as schemaregistry_v1,
        )
    except ImportError:
        from google.cloud import (
            managedkafka_schemaregistry_v1 as schemaregistry_v1,
        )


def create_schema_registry(
    project_id: str, location_id: str, schema_registry_id: str
) -> None:
    """Creates a Managed Schema Registry instance in Google Cloud.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the service is located (for example, 'us-central1').
        schema_registry_id: The client-specified schema registry instance ID (for example, 'example_schema_registry').
    """
    client = schemaregistry_v1.ManagedSchemaRegistryClient()

    schema_registry = schemaregistry_v1.SchemaRegistry()
    parent = f"projects/{project_id}/locations/{location_id}"
    request = schemaregistry_v1.CreateSchemaRegistryRequest(
        parent=parent,
        schema_registry_id=schema_registry_id,
        schema_registry=schema_registry,
    )

    try:
        response = client.create_schema_registry(request=request)
        print(f"Created schema registry: {response.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to create schema registry {schema_registry_id} in projects/{project_id}/locations/{location_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END managedkafka_v1_managedschemaregistry_schemaregistry_create]