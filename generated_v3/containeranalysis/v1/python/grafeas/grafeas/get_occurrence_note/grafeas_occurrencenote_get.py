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

# [START containeranalysis_v1_grafeas_occurrencenote_get]
import sys

from grafeas import grafeas_v1
import google.api_core.exceptions

transport = grafeas_v1.GrafeasClient.get_transport_class("grpc")(
    host="containeranalysis.googleapis.com",
    scopes=("https://www.googleapis.com/auth/cloud-platform",),
)
client = grafeas_v1.GrafeasClient(transport=transport)


def get_occurrence_note(project_id: str, occurrence_id: str) -> None:
    """Retrieves the note attached to the specified occurrence.

    Args:
        project_id: The Google Cloud project ID (for example,
          'example-project-id').
        occurrence_id: The server-generated ID of the occurrence.
    """
    name = f"projects/{project_id}/occurrences/{occurrence_id}"

    try:
        note = client.get_occurrence_note(name=name)
        print(f"Note Name: {note.name}")
        print(f"Create Time: {note.create_time}")
        print(f"Kind: {note.kind}")
        print(f"Short Description: {note.short_description}")
    except google.api_core.exceptions.NotFound as error:
        print(
            f"error: occurrence not found (project_id={project_id}, occurrence_id={occurrence_id}): {error}",
            file=sys.stderr,
        )
        raise
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to get occurrence note (project_id={project_id}, occurrence_id={occurrence_id}): {error}",
            file=sys.stderr,
        )
        raise
# [END containeranalysis_v1_grafeas_occurrencenote_get]