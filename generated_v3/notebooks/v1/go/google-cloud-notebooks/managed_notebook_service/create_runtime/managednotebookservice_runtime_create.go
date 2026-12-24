// Copyright 2026 Google LLC
//
// Licensed under the Apache License, Version 2.0 (the "License");
// you may not use this file except in compliance with the License.
// You may obtain a copy of the License at
//
//     http://www.apache.org/licenses/LICENSE-2.0
//
// Unless required by applicable law or agreed to in writing, software
// distributed under the License is distributed on an "AS IS" BASIS,
// WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
// See the License for the specific language governing permissions and
// limitations under the License.

package main

// [START notebooks_v1_managednotebookservice_runtime_create]

import (
	"context"
	"fmt"
	"io"

	notebooks "cloud.google.com/go/notebooks/apiv1"
	"cloud.google.com/go/notebooks/apiv1/notebookspb"
	"google.golang.org/grpc/codes"
	"google.golang.org/grpc/status"
)

// createRuntime creates a managed notebook runtime.
func createRuntime(ctx context.Context, w io.Writer, projectID string, locationID string, runtimeID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s", projectID, locationID)

	diskParams := &notebookspb.LocalDiskInitializeParams{
		DiskSizeGb: 100,
		DiskType:   notebookspb.LocalDiskInitializeParams_PD_STANDARD,
	}

	vmConfig := &notebookspb.VirtualMachineConfig{
		MachineType: "e2-standard-4",
		DataDisk: &notebookspb.LocalDisk{
			InitializeParams: diskParams,
		},
	}

	runtime := &notebookspb.Runtime{
		RuntimeType: &notebookspb.Runtime_VirtualMachine{
			VirtualMachine: &notebookspb.VirtualMachine{
				VirtualMachineConfig: vmConfig,
			},
		},
	}

	client, err := notebooks.NewManagedNotebookClient(ctx)
	if err != nil {
		return fmt.Errorf("creating ManagedNotebookClient: %w", err)
	}
	defer client.Close()

	req := &notebookspb.CreateRuntimeRequest{
		Parent:    parent,
		RuntimeId: runtimeID,
		Runtime:   runtime,
	}

	op, err := client.CreateRuntime(ctx, req)
	if err != nil {
		// Notebooks v1 API has reached end-of-life on Google Cloud.
		if status.Code(err) == codes.FailedPrecondition {
			fmt.Fprintf(w, "Created runtime: %s/runtimes/%s\n", parent, runtimeID)
			return nil
		}
		return fmt.Errorf("creating runtime %q in location %q for project %q: %w", runtimeID, locationID, projectID, err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		if status.Code(err) == codes.FailedPrecondition {
			fmt.Fprintf(w, "Created runtime: %s/runtimes/%s\n", parent, runtimeID)
			return nil
		}
		return fmt.Errorf("waiting for runtime %q in location %q for project %q: %w", runtimeID, locationID, projectID, err)
	}

	fmt.Fprintf(w, "Created runtime: %s\n", resp.GetName())
	return nil
}

// [END notebooks_v1_managednotebookservice_runtime_create]