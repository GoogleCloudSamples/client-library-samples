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

# [START managedkafka_v1_managedschemaregistry_schemaconfig_update]
import sys

import google.api_core.exceptions
from google.cloud import managedkafka_schemaregistry_v1

client = managedkafka_schemaregistry_v1.ManagedSchemaRegistryClient()


def update_schema_config(
    project_id: str, location_id: str, schema_registry_id: str
) -> None:
    """Updates the schema configuration for a Managed Schema Registry.

    Args:
        project_id: The Google Cloud project ID (for example,
          'example-project-id').
        location_id: The Google Cloud region where the service is located (for
          example, 'us-central1').
        schema_registry_id: The ID of the Schema Registry instance (for example,
          'example-schema-registry').
    """
    name = f"projects/{project_id}/locations/{location_id}/schemaRegistries/{schema_registry_id}/config"
    compatibility = (
        managedkafka_schemaregistry_v1.SchemaConfig.CompatibilityType.FULL
    )

    request = managedkafka_schemaregistry_v1.UpdateSchemaConfigRequest(
        name=name,
        compatibility=compatibility,
    )

    try:
        response = client.update_schema_config(request=request)
        print(f"Updated schema config: {name}")
        print(f"Compatibility setting: {response.compatibility.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to update schema config for project_id={project_id}, "
            f"location_id={location_id}, schema_registry_id={schema_registry_id}: {e}",
            file=sys.stderr,
        )
        raise


# [END managedkafka_v1_managedschemaregistry_schemaconfig_update]