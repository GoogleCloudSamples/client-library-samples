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

# [START managedkafka_v1_managedschemaregistry_check_compatibility]
import sys

import google.api_core.exceptions
from google.cloud import managedkafka_schemaregistry_v1

client = managedkafka_schemaregistry_v1.ManagedSchemaRegistryClient()


def check_compatibility(
    project_id: str,
    location_id: str,
    schema_registry_id: str,
    subject_id: str,
) -> None:
    """Checks schema compatibility against a subject in Managed Service for Apache Kafka Schema Registry.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the schema registry is located.
        schema_registry_id: The ID of the schema registry instance.
        subject_id: The ID of the schema subject.
    """
    schema = '{"type":"record","name":"User","fields":[{"name":"id","type":"string"}]}'
    name = (
        f"projects/{project_id}/locations/{location_id}/schemaRegistries/"
        f"{schema_registry_id}/compatibility/subjects/{subject_id}/versions"
    )

    request = managedkafka_schemaregistry_v1.CheckCompatibilityRequest(
        name=name,
        schema=schema,
    )

    try:
        response = client.check_compatibility(request=request)
        print(f"Is compatible: {response.is_compatible}")
    except google.api_core.exceptions.NotFound as err:
        print(
            f"Error: Check that the resource exists and the ID is correct: {err}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as err:
        print(
            f"Error: CheckCompatibility request failed for subject {subject_id} "
            f"in schema registry {schema_registry_id}, location {location_id}, "
            f"project {project_id}: {err}",
            file=sys.stderr,
        )


# [END managedkafka_v1_managedschemaregistry_check_compatibility]