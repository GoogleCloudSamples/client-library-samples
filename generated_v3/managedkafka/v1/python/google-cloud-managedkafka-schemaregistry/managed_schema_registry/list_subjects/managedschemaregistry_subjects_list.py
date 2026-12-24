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

# [START managedkafka_v1_managedschemaregistry_subjects_list]
import json
import sys

import google.api_core.exceptions
from google.cloud import managedkafka_schemaregistry_v1

client = managedkafka_schemaregistry_v1.ManagedSchemaRegistryClient()


def list_subjects(project_id: str, location_id: str, schema_registry_id: str) -> None:
    """Lists subjects in a Managed Service for Apache Kafka Schema Registry.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the schema registry is located (for example, 'us-central1').
        schema_registry_id: The caller-chosen ID of the Schema Registry (for example, 'example-schema-registry').
    """
    parent = (
        f"projects/{project_id}/locations/{location_id}/"
        f"schemaRegistries/{schema_registry_id}"
    )

    request = managedkafka_schemaregistry_v1.ListSubjectsRequest(parent=parent)

    try:
        response = client.list_subjects(request=request)
        subjects = json.loads(response.data.decode("utf-8"))
        for subject in subjects:
            print(f"Subject: {subject}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to list subjects in project '{project_id}', "
            f"location '{location_id}', schema registry '{schema_registry_id}': {error}",
            file=sys.stderr,
        )
        raise
# [END managedkafka_v1_managedschemaregistry_subjects_list]