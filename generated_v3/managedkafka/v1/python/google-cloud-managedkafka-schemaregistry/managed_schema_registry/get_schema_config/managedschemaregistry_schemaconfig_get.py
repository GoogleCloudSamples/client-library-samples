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

# [START managedkafka_v1_managedschemaregistry_schemaconfig_get]
import sys

import google.api_core.exceptions
from google.cloud import managedkafka_schemaregistry_v1


def get_schema_config(
    project_id: str, location_id: str, schema_registry_id: str
) -> None:
    """Retrieves the configuration for a managed schema registry.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the schema registry is located.
        schema_registry_id: The ID of the schema registry instance.
    """
    client = managedkafka_schemaregistry_v1.ManagedSchemaRegistryClient()

    name = (
        f"projects/{project_id}/locations/{location_id}/"
        f"schemaRegistries/{schema_registry_id}/config"
    )

    request = managedkafka_schemaregistry_v1.GetSchemaConfigRequest(name=name)

    try:
        response = client.get_schema_config(request=request)
        print(f"Retrieved schema config: {name}")
        print(f"Compatibility: {response.compatibility.name}")
        print(f"Normalize: {response.normalize}")
    except google.api_core.exceptions.GoogleAPICallError as err:
        print(
            f"error: failed to get schema config for project_id={project_id}, "
            f"location_id={location_id}, schema_registry_id={schema_registry_id}: {err}",
            file=sys.stderr,
        )
        raise


# [END managedkafka_v1_managedschemaregistry_schemaconfig_get]