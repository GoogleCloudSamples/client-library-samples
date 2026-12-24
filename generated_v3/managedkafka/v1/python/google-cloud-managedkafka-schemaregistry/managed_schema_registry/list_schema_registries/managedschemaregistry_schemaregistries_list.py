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

# [START managedkafka_v1_managedschemaregistry_schemaregistries_list]
import sys

import google.api_core.exceptions
from google.cloud import managedkafka_schemaregistry_v1

client = managedkafka_schemaregistry_v1.ManagedSchemaRegistryClient()


def list_schema_registries(project_id: str, location_id: str) -> None:
    """List schema registries in a Google Cloud project and region.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id')
        location_id: The Google Cloud region where the service is located (for
          example, 'us-central1')
    """
    parent = f"projects/{project_id}/locations/{location_id}"

    try:
        response = client.list_schema_registries(parent=parent)
        for schema_registry in response.schema_registries:
            print(f"Schema Registry: {schema_registry.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to list schema registries for project_id={project_id} location_id={location_id}: {error.message}",
            file=sys.stderr,
        )
        raise
# [END managedkafka_v1_managedschemaregistry_schemaregistries_list]