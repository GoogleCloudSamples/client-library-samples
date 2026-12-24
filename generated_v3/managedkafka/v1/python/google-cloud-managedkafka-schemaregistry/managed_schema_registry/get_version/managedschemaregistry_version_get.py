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

# [START managedkafka_v1_managedschemaregistry_version_get]
import sys

import google.api_core.exceptions
from google.cloud import managedkafka_schemaregistry_v1


def get_version(
    project_id: str,
    location_id: str,
    schema_registry_id: str,
    subject_id: str,
    version_id: str,
) -> None:
    """Gets a schema version from the Managed Schema Registry.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the service is located (for example, 'us-central1').
        schema_registry_id: The identifier of the schema registry (for example, 'example-registry').
        subject_id: The identifier of the subject (for example, 'example-topic-value').
        version_id: The version ID or alias of the schema (for example, '1' or 'latest').
    """
    name = (
        f"projects/{project_id}/locations/{location_id}/"
        f"schemaRegistries/{schema_registry_id}/"
        f"subjects/{subject_id}/versions/{version_id}"
    )

    client = managedkafka_schemaregistry_v1.ManagedSchemaRegistryClient()
    request = managedkafka_schemaregistry_v1.GetVersionRequest(name=name)

    try:
        response = client.get_version(request=request)
        print(f"Schema ID: {response.schema_id}")
        print(f"Schema Type: {response.schema_type.name}")
        print(f"Subject: {response.subject}")
        print(f"Version ID: {response.version_id}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to get schema version (project_id={project_id}, "
            f"location_id={location_id}, schema_registry_id={schema_registry_id}, "
            f"subject_id={subject_id}, version_id={version_id}): {e}",
            file=sys.stderr,
        )
        raise
# [END managedkafka_v1_managedschemaregistry_version_get]