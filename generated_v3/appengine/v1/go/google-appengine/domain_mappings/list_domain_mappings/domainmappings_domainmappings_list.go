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

// [START appengine_v1_domainmappings_domainmappings_list]

import (
	"context"
	"errors"
	"fmt"
	"io"

	appengine "cloud.google.com/go/appengine/apiv1"
	appenginepb "cloud.google.com/go/appengine/apiv1/appenginepb"
	"google.golang.org/api/iterator"
)

// listDomainMappings retrieves all domain mappings for an App Engine application.
func listDomainMappings(ctx context.Context, w io.Writer, projectID string) error {
	parent := fmt.Sprintf("apps/%s", projectID)

	client, err := appengine.NewDomainMappingsClient(ctx)
	if err != nil {
		return fmt.Errorf("creating domain mappings client for project %q: %w", projectID, err)
	}
	defer client.Close()

	req := &appenginepb.ListDomainMappingsRequest{
		Parent: parent,
	}

	it := client.ListDomainMappings(ctx, req)
	var count int
	for {
		mapping, err := it.Next()
		if errors.Is(err, iterator.Done) {
			break
		}
		if err != nil {
			return fmt.Errorf("listing domain mappings in project %q: %w", projectID, err)
		}
		fmt.Fprintf(w, "Domain mapping: %s\n", mapping.GetName())
		count++
	}

	if count == 0 {
		fmt.Fprintln(w, "No domain mappings found.")
	}

	return nil
}

// [END appengine_v1_domainmappings_domainmappings_list]