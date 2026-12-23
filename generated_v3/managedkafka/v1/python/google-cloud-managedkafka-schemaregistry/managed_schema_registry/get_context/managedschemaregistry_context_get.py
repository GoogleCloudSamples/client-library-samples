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

# [START managedkafka_v1_managedschemaregistry_context_get]
import sys

import google.api_core.exceptions
from google.cloud import managedkafka_schemaregistry_v1

client = managedkafka_schemaregistry_v1.ManagedSchemaRegistryClient()


def get_context(
    project_id: str,
    location_id: str,
    schema_registry_id: str,
    context_id: str,
) -> None:
    """Retrieves a schema context from a Managed Service for Apache Kafka Schema Registry.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the Schema Registry is located (for example, 'us-central1').
        schema_registry_id: The ID of the Schema Registry instance (for example, 'example-schema-registry').
        context_id: The ID of the context to retrieve (for example, 'default').
    """
    name = (
        f"projects/{project_id}/locations/{location_id}/"
        f"schemaRegistries/{schema_registry_id}/contexts/{context_id}"
    )

    request = managedkafka_schemaregistry_v1.GetContextRequest(name=name)

    try:
        response = client.get_context(request=request)
        print(f"Retrieved context: {response.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to get context project_id={project_id} "
            f"location_id={location_id} schema_registry_id={schema_registry_id} "
            f"context_id={context_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END managedkafka_v1_managedschemaregistry_context_get]